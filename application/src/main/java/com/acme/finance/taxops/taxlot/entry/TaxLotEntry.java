package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.kit.text.Text;

/** A tax lot entry. Its code is unique within a tenant. */
public final class TaxLotEntry {
    private final String code;
    private final String name;
    private int version;
    private final String label;
    private final String externalRef;
    private TaxLotEntryStatus status;

    public TaxLotEntry(
            String code,
            String name,
            int version,
            String label,
            String externalRef,
            TaxLotEntryStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.label = label;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getLabel() {
        return label;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public TaxLotEntryStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotEntryStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == TaxLotEntryStatus.PUBLISHED || next == TaxLotEntryStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == TaxLotEntryStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "tax lot entry", code);
    }

    public double measuredValue() {
        return (double) version;
    }

    public TaxLotEntry copy() {
        return new TaxLotEntry(code, name, version, label, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

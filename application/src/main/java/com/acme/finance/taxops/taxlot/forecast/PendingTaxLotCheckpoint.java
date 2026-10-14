package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.text.Text;

/** A pending tax lot checkpoint. Its code is unique within a tenant. */
public final class PendingTaxLotCheckpoint {
    private final String code;
    private final String label;
    private final String entityCode;
    private final String source;
    private int version;
    private final String currency;
    private final boolean visible;
    private final String externalRef;
    private PendingTaxLotCheckpointStatus status;

    public PendingTaxLotCheckpoint(
            String code,
            String label,
            String entityCode,
            String source,
            int version,
            String currency,
            boolean visible,
            String externalRef,
            PendingTaxLotCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.source = source;
        this.version = version;
        this.currency = currency;
        this.visible = visible;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getSource() {
        return source;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCurrency() {
        return currency;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public PendingTaxLotCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(PendingTaxLotCheckpointStatus status) {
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

    public boolean canMoveTo(PendingTaxLotCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingTaxLotCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending tax lot checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "pending tax lot checkpoint", code);
    }

    public double measuredValue() {
        return (double) version;
    }

    public PendingTaxLotCheckpoint copy() {
        return new PendingTaxLotCheckpoint(
                code,
                label,
                entityCode,
                source,
                version,
                currency,
                visible,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

package com.acme.finance.taxops.taxreturn.template;

import com.acme.finance.kit.text.Text;

/** A tax return template. Its code is unique within a tenant. */
public final class TaxReturnTemplate {
    private final String code;
    private final String title;
    private int version;
    private final int sequence;
    private final String costCenter;
    private final String currency;
    private TaxReturnTemplateStatus status;

    public TaxReturnTemplate(
            String code,
            String title,
            int version,
            int sequence,
            String costCenter,
            String currency,
            TaxReturnTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.sequence = sequence;
        this.costCenter = costCenter;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getSequence() {
        return sequence;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getCurrency() {
        return currency;
    }

    public TaxReturnTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnTemplateStatus next) {
        switch (status) {
            case IDLE -> {
                return next == TaxReturnTemplateStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == TaxReturnTemplateStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveValue() {
        return Math.round(((double) version + (double) sequence) * 100.0) / 100.0;
    }

    public TaxReturnTemplate copy() {
        return new TaxReturnTemplate(code, title, version, sequence, costCenter, currency, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

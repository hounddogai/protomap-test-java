package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.kit.text.Text;

/** A consolidation quota. Its code is unique within a tenant. */
public final class ConsolidationQuota {
    private final String code;
    private final String label;
    private final String entityCode;
    private final String fiscalPeriod;
    private final String timezone;
    private final int quantity;
    private ConsolidationQuotaStatus status;

    public ConsolidationQuota(
            String code,
            String label,
            String entityCode,
            String fiscalPeriod,
            String timezone,
            int quantity,
            ConsolidationQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.fiscalPeriod = fiscalPeriod;
        this.timezone = timezone;
        this.quantity = quantity;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getQuantity() {
        return quantity;
    }

    public ConsolidationQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ConsolidationQuotaStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ConsolidationQuotaStatus.REJECTED || next == ConsolidationQuotaStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public ConsolidationQuota copy() {
        return new ConsolidationQuota(code, label, entityCode, fiscalPeriod, timezone, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

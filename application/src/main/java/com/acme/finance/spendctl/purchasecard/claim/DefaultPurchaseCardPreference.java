package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.text.Text;

/** The record of a default purchase card preference and its current status. */
public final class DefaultPurchaseCardPreference {
    private String code;
    private String label;
    private final String entityCode;
    private int sequence;
    private String costCenter;
    private DefaultPurchaseCardPreferenceStatus status;

    public DefaultPurchaseCardPreference(
            String code,
            String label,
            String entityCode,
            int sequence,
            String costCenter,
            DefaultPurchaseCardPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.sequence = sequence;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public DefaultPurchaseCardPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultPurchaseCardPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultPurchaseCardPreferenceStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == DefaultPurchaseCardPreferenceStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DefaultPurchaseCardPreferenceStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == DefaultPurchaseCardPreferenceStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DefaultPurchaseCardPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default purchase card preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "default purchase card preference", code);
    }

    public double measuredValue() {
        return (double) sequence;
    }

    public DefaultPurchaseCardPreference copy() {
        return new DefaultPurchaseCardPreference(code, label, entityCode, sequence, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

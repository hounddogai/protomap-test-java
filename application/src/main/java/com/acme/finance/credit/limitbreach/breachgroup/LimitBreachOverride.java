package com.acme.finance.credit.limitbreach.breachgroup;

import com.acme.finance.kit.text.Text;

/** A limit breach override. Its code is unique within a tenant. */
public final class LimitBreachOverride {
    private final String code;
    private final String label;
    private final String costCenter;
    private final String ledgerCode;
    private final int sequence;
    private final String phone;
    private int endsAt;
    private final String contactEmail;
    private LimitBreachOverrideStatus status;

    public LimitBreachOverride(
            String code,
            String label,
            String costCenter,
            String ledgerCode,
            int sequence,
            String phone,
            int endsAt,
            String contactEmail,
            LimitBreachOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.ledgerCode = ledgerCode;
        this.sequence = sequence;
        this.phone = phone;
        this.endsAt = endsAt;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getSequence() {
        return sequence;
    }

    public String getPhone() {
        return phone;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public LimitBreachOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachOverrideStatus status) {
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

    public boolean canMoveTo(LimitBreachOverrideStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "limit breach override", code);
    }

    public double adjustedValue() {
        return Math.round(((double) sequence - (double) endsAt) * 100.0) / 100.0;
    }

    public LimitBreachOverride copy() {
        return new LimitBreachOverride(
                code,
                label,
                costCenter,
                ledgerCode,
                sequence,
                phone,
                endsAt,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

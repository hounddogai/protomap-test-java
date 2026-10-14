package com.acme.finance.revrec.billing.billingsnapshot;

import com.acme.finance.kit.text.Text;

/** A batched billing group as the billing team keeps it. */
public final class BatchedBillingGroup {
    private final String code;
    private final String label;
    private final int valueDate;
    private final String name;
    private final String externalRef;
    private final String currency;
    private final double principal;
    private BatchedBillingGroupStatus status;

    public BatchedBillingGroup(
            String code,
            String label,
            int valueDate,
            String name,
            String externalRef,
            String currency,
            double principal,
            BatchedBillingGroupStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.name = name;
        this.externalRef = externalRef;
        this.currency = currency;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getName() {
        return name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getCurrency() {
        return currency;
    }

    public double getPrincipal() {
        return principal;
    }

    public BatchedBillingGroupStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedBillingGroupStatus status) {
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

    public boolean canMoveTo(BatchedBillingGroupStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == BatchedBillingGroupStatus.STOPPED;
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
                return next == BatchedBillingGroupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BatchedBillingGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched billing group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netTotal() {
        return Math.round((principal + (double) valueDate) * 100.0) / 100.0;
    }

    public BatchedBillingGroup copy() {
        return new BatchedBillingGroup(code, label, valueDate, name, externalRef, currency, principal, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

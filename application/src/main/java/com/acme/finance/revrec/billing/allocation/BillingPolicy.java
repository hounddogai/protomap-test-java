package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.text.Text;

/** One billing policy, with what the planners need to act on it. */
public final class BillingPolicy {
    private String code;
    private String label;
    private final String costCenter;
    private String invoiceRef;
    private final boolean pinned;
    private final double taxRate;
    private final String phone;
    private final double ceiling;
    private int endsAt;
    private final double discount;
    private final int limit;
    private BillingPolicyStatus status;

    public BillingPolicy(
            String code,
            String label,
            String costCenter,
            String invoiceRef,
            boolean pinned,
            double taxRate,
            String phone,
            double ceiling,
            int endsAt,
            double discount,
            int limit,
            BillingPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.invoiceRef = invoiceRef;
        this.pinned = pinned;
        this.taxRate = taxRate;
        this.phone = phone;
        this.ceiling = ceiling;
        this.endsAt = endsAt;
        this.discount = discount;
        this.limit = limit;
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

    public String getCostCenter() {
        return costCenter;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getPhone() {
        return phone;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getDiscount() {
        return discount;
    }

    public int getLimit() {
        return limit;
    }

    public BillingPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(BillingPolicyStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BillingPolicyStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BillingPolicyStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == BillingPolicyStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(BillingPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedValue() {
        return Math.round((discount - (double) endsAt) * 100.0) / 100.0;
    }

    public BillingPolicy copy() {
        return new BillingPolicy(
                code,
                label,
                costCenter,
                invoiceRef,
                pinned,
                taxRate,
                phone,
                ceiling,
                endsAt,
                discount,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

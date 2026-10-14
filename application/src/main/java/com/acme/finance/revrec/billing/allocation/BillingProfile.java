package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a billing profile and its current status. */
public final class BillingProfile {
    private final String code;
    private String label;
    private String phone;
    private final double rate;
    private final boolean archived;
    private int endsAt;
    private final int capacity;
    private BillingProfileStatus status;

    public BillingProfile(
            String code,
            String label,
            String phone,
            double rate,
            boolean archived,
            int endsAt,
            int capacity,
            BillingProfileStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.rate = rate;
        this.archived = archived;
        this.endsAt = endsAt;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getRate() {
        return rate;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public BillingProfileStatus getStatus() {
        return status;
    }

    public void setStatus(BillingProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BillingProfileStatus next) {
        switch (status) {
            case OPEN -> {
                return next == BillingProfileStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == BillingProfileStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == BillingProfileStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == BillingProfileStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(BillingProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedLoad() {
        return Math.round(((double) capacity - rate) * 100.0) / 100.0;
    }

    public BillingProfile copy() {
        return new BillingProfile(code, label, phone, rate, archived, endsAt, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

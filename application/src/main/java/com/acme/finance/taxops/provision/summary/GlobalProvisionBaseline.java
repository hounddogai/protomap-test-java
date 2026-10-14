package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.text.Text;

/** A global provision baseline as the provision team keeps it. */
public final class GlobalProvisionBaseline {
    private final String code;
    private String title;
    private final boolean pinned;
    private String ownerId;
    private String notes;
    private int endsAt;
    private final double weight;
    private final String currency;
    private final String locale;
    private final double taxRate;
    private GlobalProvisionBaselineStatus status;

    public GlobalProvisionBaseline(
            String code,
            String title,
            boolean pinned,
            String ownerId,
            String notes,
            int endsAt,
            double weight,
            String currency,
            String locale,
            double taxRate,
            GlobalProvisionBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.ownerId = ownerId;
        this.notes = notes;
        this.endsAt = endsAt;
        this.weight = weight;
        this.currency = currency;
        this.locale = locale;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getWeight() {
        return weight;
    }

    public String getCurrency() {
        return currency;
    }

    public String getLocale() {
        return locale;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public GlobalProvisionBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalProvisionBaselineStatus status) {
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

    public boolean canMoveTo(GlobalProvisionBaselineStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == GlobalProvisionBaselineStatus.RESOLVED || next == GlobalProvisionBaselineStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalProvisionBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global provision baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round(taxRate * (double) endsAt * 100.0) / 100.0;
    }

    public GlobalProvisionBaseline copy() {
        return new GlobalProvisionBaseline(
                code,
                title,
                pinned,
                ownerId,
                notes,
                endsAt,
                weight,
                currency,
                locale,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}

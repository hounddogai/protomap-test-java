package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.text.Text;

/** A seasonal purchase card profile as the purchase card team keeps it. */
public final class SeasonalPurchaseCardProfile {
    private final String code;
    private final String name;
    private final String phone;
    private final int durationMinutes;
    private final String reviewer;
    private SeasonalPurchaseCardProfileStatus status;

    public SeasonalPurchaseCardProfile(
            String code,
            String name,
            String phone,
            int durationMinutes,
            String reviewer,
            SeasonalPurchaseCardProfileStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.durationMinutes = durationMinutes;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getReviewer() {
        return reviewer;
    }

    public SeasonalPurchaseCardProfileStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalPurchaseCardProfileStatus status) {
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

    public boolean canMoveTo(SeasonalPurchaseCardProfileStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SeasonalPurchaseCardProfileStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == SeasonalPurchaseCardProfileStatus.REJECTED || next == SeasonalPurchaseCardProfileStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == SeasonalPurchaseCardProfileStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SeasonalPurchaseCardProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal purchase card profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public SeasonalPurchaseCardProfile copy() {
        return new SeasonalPurchaseCardProfile(code, name, phone, durationMinutes, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.text.Text;

/** A headcount plan override. Its code is unique within a tenant. */
public final class HeadcountPlanOverride {
    private final String code;
    private String name;
    private final double amount;
    private final int durationMinutes;
    private final String category;
    private String glAccount;
    private final boolean archived;
    private HeadcountPlanOverrideStatus status;

    public HeadcountPlanOverride(
            String code,
            String name,
            double amount,
            int durationMinutes,
            String category,
            String glAccount,
            boolean archived,
            HeadcountPlanOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.durationMinutes = durationMinutes;
        this.category = category;
        this.glAccount = glAccount;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getAmount() {
        return amount;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getCategory() {
        return category;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public boolean isArchived() {
        return archived;
    }

    public HeadcountPlanOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanOverrideStatus status) {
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

    public boolean canMoveTo(HeadcountPlanOverrideStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == HeadcountPlanOverrideStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == HeadcountPlanOverrideStatus.IN_PROGRESS || next == HeadcountPlanOverrideStatus.COMPLETED;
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
                return next == HeadcountPlanOverrideStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "headcount plan override", code);
    }

    public double weightedExposure() {
        return Math.round(((double) durationMinutes - amount) * 100.0) / 100.0;
    }

    public HeadcountPlanOverride copy() {
        return new HeadcountPlanOverride(code, name, amount, durationMinutes, category, glAccount, archived, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

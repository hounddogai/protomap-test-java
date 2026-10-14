package com.acme.finance.leasing.renewal.proposal;

import com.acme.finance.kit.text.Text;

/** One weighted renewal override, with what the planners need to act on it. */
public final class WeightedRenewalOverride {
    private String code;
    private String name;
    private String glAccount;
    private final double interestRate;
    private String ownerId;
    private final String reviewer;
    private WeightedRenewalOverrideStatus status;

    public WeightedRenewalOverride(
            String code,
            String name,
            String glAccount,
            double interestRate,
            String ownerId,
            String reviewer,
            WeightedRenewalOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.interestRate = interestRate;
        this.ownerId = ownerId;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getReviewer() {
        return reviewer;
    }

    public WeightedRenewalOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedRenewalOverrideStatus status) {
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

    public boolean canMoveTo(WeightedRenewalOverrideStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == WeightedRenewalOverrideStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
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

    public void moveTo(WeightedRenewalOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted renewal override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return interestRate;
    }

    public WeightedRenewalOverride copy() {
        return new WeightedRenewalOverride(code, name, glAccount, interestRate, ownerId, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

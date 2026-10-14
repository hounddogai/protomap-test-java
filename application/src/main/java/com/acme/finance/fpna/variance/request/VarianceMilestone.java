package com.acme.finance.fpna.variance.request;

import com.acme.finance.kit.text.Text;

/** One variance milestone, with what the planners need to act on it. */
public final class VarianceMilestone {
    private final String code;
    private final String name;
    private int endsAt;
    private final String description;
    private final String entityCode;
    private final boolean approved;
    private final double budget;
    private final String glAccount;
    private final double interestRate;
    private VarianceMilestoneStatus status;

    public VarianceMilestone(
            String code,
            String name,
            int endsAt,
            String description,
            String entityCode,
            boolean approved,
            double budget,
            String glAccount,
            double interestRate,
            VarianceMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.description = description;
        this.entityCode = entityCode;
        this.approved = approved;
        this.budget = budget;
        this.glAccount = glAccount;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getDescription() {
        return description;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getBudget() {
        return budget;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public VarianceMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceMilestoneStatus status) {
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

    public boolean canMoveTo(VarianceMilestoneStatus next) {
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
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == VarianceMilestoneStatus.REOPENED;
            }
            case REOPENED -> {
                return next == VarianceMilestoneStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(VarianceMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedValue() {
        return Math.round((budget - (double) endsAt) * 100.0) / 100.0;
    }

    public VarianceMilestone copy() {
        return new VarianceMilestone(
                code,
                name,
                endsAt,
                description,
                entityCode,
                approved,
                budget,
                glAccount,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

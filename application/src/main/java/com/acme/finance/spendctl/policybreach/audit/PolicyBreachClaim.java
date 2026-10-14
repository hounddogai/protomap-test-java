package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.text.Text;

/** One policy breach claim, with what the planners need to act on it. */
public final class PolicyBreachClaim {
    private final String code;
    private final String title;
    private final double budget;
    private String glAccount;
    private final int batchSize;
    private String region;
    private int expiresAt;
    private final boolean archived;
    private final int attempts;
    private PolicyBreachClaimStatus status;

    public PolicyBreachClaim(
            String code,
            String title,
            double budget,
            String glAccount,
            int batchSize,
            String region,
            int expiresAt,
            boolean archived,
            int attempts,
            PolicyBreachClaimStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.glAccount = glAccount;
        this.batchSize = batchSize;
        this.region = region;
        this.expiresAt = expiresAt;
        this.archived = archived;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getAttempts() {
        return attempts;
    }

    public PolicyBreachClaimStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PolicyBreachClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == PolicyBreachClaimStatus.ACTIVE || next == PolicyBreachClaimStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == PolicyBreachClaimStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) batchSize + (double) attempts) * 100.0) / 100.0;
    }

    public PolicyBreachClaim copy() {
        return new PolicyBreachClaim(
                code,
                title,
                budget,
                glAccount,
                batchSize,
                region,
                expiresAt,
                archived,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}

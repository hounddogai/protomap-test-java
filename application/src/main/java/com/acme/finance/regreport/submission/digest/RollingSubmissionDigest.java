package com.acme.finance.regreport.submission.digest;

import com.acme.finance.kit.text.Text;

/** A rolling submission digest. Its code is unique within a tenant. */
public final class RollingSubmissionDigest {
    private final String code;
    private final String name;
    private final double budget;
    private final boolean pinned;
    private final String glAccount;
    private final int priority;
    private final double score;
    private final double interestRate;
    private final String checksum;
    private final double fxRate;
    private RollingSubmissionDigestStatus status;

    public RollingSubmissionDigest(
            String code,
            String name,
            double budget,
            boolean pinned,
            String glAccount,
            int priority,
            double score,
            double interestRate,
            String checksum,
            double fxRate,
            RollingSubmissionDigestStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.pinned = pinned;
        this.glAccount = glAccount;
        this.priority = priority;
        this.score = score;
        this.interestRate = interestRate;
        this.checksum = checksum;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getPriority() {
        return priority;
    }

    public double getScore() {
        return score;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getFxRate() {
        return fxRate;
    }

    public RollingSubmissionDigestStatus getStatus() {
        return status;
    }

    public void setStatus(RollingSubmissionDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingSubmissionDigestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == RollingSubmissionDigestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingSubmissionDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling submission digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedExposure() {
        return Math.round((fxRate - budget) * 100.0) / 100.0;
    }

    public RollingSubmissionDigest copy() {
        return new RollingSubmissionDigest(
                code,
                name,
                budget,
                pinned,
                glAccount,
                priority,
                score,
                interestRate,
                checksum,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

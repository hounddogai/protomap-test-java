package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.text.Text;

/** The record of a primary spend limit digest and its current status. */
public final class PrimarySpendLimitDigest {
    private final String code;
    private String name;
    private String reviewer;
    private final boolean archived;
    private final double rate;
    private final int limit;
    private final double ceiling;
    private PrimarySpendLimitDigestStatus status;

    public PrimarySpendLimitDigest(
            String code,
            String name,
            String reviewer,
            boolean archived,
            double rate,
            int limit,
            double ceiling,
            PrimarySpendLimitDigestStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.archived = archived;
        this.rate = rate;
        this.limit = limit;
        this.ceiling = ceiling;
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

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getRate() {
        return rate;
    }

    public int getLimit() {
        return limit;
    }

    public double getCeiling() {
        return ceiling;
    }

    public PrimarySpendLimitDigestStatus getStatus() {
        return status;
    }

    public void setStatus(PrimarySpendLimitDigestStatus status) {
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

    public boolean canMoveTo(PrimarySpendLimitDigestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == PrimarySpendLimitDigestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PrimarySpendLimitDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary spend limit digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedLoad() {
        return Math.round((rate - (double) limit) * 100.0) / 100.0;
    }

    public PrimarySpendLimitDigest copy() {
        return new PrimarySpendLimitDigest(code, name, reviewer, archived, rate, limit, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

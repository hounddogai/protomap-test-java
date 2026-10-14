package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.text.Text;

/** A lenient collateral exception as the collateral team keeps it. */
public final class LenientCollateralException {
    private final String code;
    private final String name;
    private final double interestRate;
    private int expiresAt;
    private final String source;
    private final int sequence;
    private final String summary;
    private final int limit;
    private final double ceiling;
    private final String glAccount;
    private final double score;
    private LenientCollateralExceptionStatus status;

    public LenientCollateralException(
            String code,
            String name,
            double interestRate,
            int expiresAt,
            String source,
            int sequence,
            String summary,
            int limit,
            double ceiling,
            String glAccount,
            double score,
            LenientCollateralExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.expiresAt = expiresAt;
        this.source = source;
        this.sequence = sequence;
        this.summary = summary;
        this.limit = limit;
        this.ceiling = ceiling;
        this.glAccount = glAccount;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getSource() {
        return source;
    }

    public int getSequence() {
        return sequence;
    }

    public String getSummary() {
        return summary;
    }

    public int getLimit() {
        return limit;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getScore() {
        return score;
    }

    public LenientCollateralExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCollateralExceptionStatus status) {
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

    public boolean canMoveTo(LenientCollateralExceptionStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == LenientCollateralExceptionStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == LenientCollateralExceptionStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LenientCollateralExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient collateral exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round((ceiling + (double) expiresAt) * 100.0) / 100.0;
    }

    public LenientCollateralException copy() {
        return new LenientCollateralException(
                code,
                name,
                interestRate,
                expiresAt,
                source,
                sequence,
                summary,
                limit,
                ceiling,
                glAccount,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.text.Text;

/** One default spend limit preference, with what the planners need to act on it. */
public final class DefaultSpendLimitPreference {
    private final String code;
    private final String title;
    private final int batchSize;
    private final int attempts;
    private final double score;
    private DefaultSpendLimitPreferenceStatus status;

    public DefaultSpendLimitPreference(
            String code,
            String title,
            int batchSize,
            int attempts,
            double score,
            DefaultSpendLimitPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.attempts = attempts;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getScore() {
        return score;
    }

    public DefaultSpendLimitPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultSpendLimitPreferenceStatus status) {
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

    public boolean canMoveTo(DefaultSpendLimitPreferenceStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == DefaultSpendLimitPreferenceStatus.SUSPENDED || next == DefaultSpendLimitPreferenceStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == DefaultSpendLimitPreferenceStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DefaultSpendLimitPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default spend limit preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "default spend limit preference", code);
    }

    public double projectedVolume() {
        return Math.round(((double) batchSize + (double) attempts) * 100.0) / 100.0;
    }

    public DefaultSpendLimitPreference copy() {
        return new DefaultSpendLimitPreference(code, title, batchSize, attempts, score, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

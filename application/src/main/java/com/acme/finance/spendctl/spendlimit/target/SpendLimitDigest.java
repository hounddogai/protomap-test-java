package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.text.Text;

/** One spend limit digest, with what the planners need to act on it. */
public final class SpendLimitDigest {
    private String code;
    private final String name;
    private final double approvalLimit;
    private final boolean pinned;
    private final double weight;
    private final int batchSize;
    private final boolean visible;
    private int endsAt;
    private String locale;
    private final double maximum;
    private final int updatedAt;
    private SpendLimitDigestStatus status;

    public SpendLimitDigest(
            String code,
            String name,
            double approvalLimit,
            boolean pinned,
            double weight,
            int batchSize,
            boolean visible,
            int endsAt,
            String locale,
            double maximum,
            int updatedAt,
            SpendLimitDigestStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.pinned = pinned;
        this.weight = weight;
        this.batchSize = batchSize;
        this.visible = visible;
        this.endsAt = endsAt;
        this.locale = locale;
        this.maximum = maximum;
        this.updatedAt = updatedAt;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getWeight() {
        return weight;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public SpendLimitDigestStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitDigestStatus status) {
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

    public boolean canMoveTo(SpendLimitDigestStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SpendLimitDigestStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SpendLimitDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "spend limit digest", code);
    }

    public double weightedTotal() {
        return Math.round((maximum + (double) endsAt) * 100.0) / 100.0;
    }

    public SpendLimitDigest copy() {
        return new SpendLimitDigest(
                code,
                name,
                approvalLimit,
                pinned,
                weight,
                batchSize,
                visible,
                endsAt,
                locale,
                maximum,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}

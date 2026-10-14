package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.text.Text;

/** A credit line score. Its code is unique within a tenant. */
public final class CreditLineScore {
    private final String code;
    private final String label;
    private final boolean visible;
    private int revision;
    private final boolean pinned;
    private final int durationMinutes;
    private final double weight;
    private int expiresAt;
    private final String channel;
    private final String summary;
    private CreditLineScoreStatus status;

    public CreditLineScore(
            String code,
            String label,
            boolean visible,
            int revision,
            boolean pinned,
            int durationMinutes,
            double weight,
            int expiresAt,
            String channel,
            String summary,
            CreditLineScoreStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.revision = revision;
        this.pinned = pinned;
        this.durationMinutes = durationMinutes;
        this.weight = weight;
        this.expiresAt = expiresAt;
        this.channel = channel;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getWeight() {
        return weight;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getChannel() {
        return channel;
    }

    public String getSummary() {
        return summary;
    }

    public CreditLineScoreStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineScoreStatus status) {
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

    public boolean canMoveTo(CreditLineScoreStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == CreditLineScoreStatus.REJECTED || next == CreditLineScoreStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == CreditLineScoreStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CreditLineScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "credit line score", code);
    }

    public double weightedValue() {
        return Math.round(weight * (double) expiresAt * 100.0) / 100.0;
    }

    public CreditLineScore copy() {
        return new CreditLineScore(
                code,
                label,
                visible,
                revision,
                pinned,
                durationMinutes,
                weight,
                expiresAt,
                channel,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

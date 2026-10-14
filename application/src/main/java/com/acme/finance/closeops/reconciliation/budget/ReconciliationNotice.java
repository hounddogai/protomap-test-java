package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.text.Text;

/** A reconciliation notice. Its code is unique within a tenant. */
public final class ReconciliationNotice {
    private final String code;
    private final String title;
    private final int durationMinutes;
    private final String ownerId;
    private final double fxRate;
    private final double threshold;
    private final double taxRate;
    private final String category;
    private final double score;
    private int expiresAt;
    private final String segment;
    private ReconciliationNoticeStatus status;

    public ReconciliationNotice(
            String code,
            String title,
            int durationMinutes,
            String ownerId,
            double fxRate,
            double threshold,
            double taxRate,
            String category,
            double score,
            int expiresAt,
            String segment,
            ReconciliationNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.ownerId = ownerId;
        this.fxRate = fxRate;
        this.threshold = threshold;
        this.taxRate = taxRate;
        this.category = category;
        this.score = score;
        this.expiresAt = expiresAt;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCategory() {
        return category;
    }

    public double getScore() {
        return score;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getSegment() {
        return segment;
    }

    public ReconciliationNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationNoticeStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedValue() {
        return Math.round(((double) expiresAt + fxRate) * 100.0) / 100.0;
    }

    public ReconciliationNotice copy() {
        return new ReconciliationNotice(
                code,
                title,
                durationMinutes,
                ownerId,
                fxRate,
                threshold,
                taxRate,
                category,
                score,
                expiresAt,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

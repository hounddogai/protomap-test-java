package com.acme.finance.spendctl.spendlimit.claim;

import com.acme.finance.kit.text.Text;

/** A spend limit draft as the spend limit team keeps it. */
public final class SpendLimitDraft {
    private final String code;
    private final String title;
    private int createdAt;
    private final double ceiling;
    private final double weight;
    private final double budget;
    private SpendLimitDraftStatus status;

    public SpendLimitDraft(
            String code,
            String title,
            int createdAt,
            double ceiling,
            double weight,
            double budget,
            SpendLimitDraftStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.ceiling = ceiling;
        this.weight = weight;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getWeight() {
        return weight;
    }

    public double getBudget() {
        return budget;
    }

    public SpendLimitDraftStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitDraftStatus next) {
        switch (status) {
            case NEW -> {
                return next == SpendLimitDraftStatus.DONE;
            }
            case QUEUED -> {
                return next == SpendLimitDraftStatus.RUNNING || next == SpendLimitDraftStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == SpendLimitDraftStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedExposure() {
        return Math.round((budget + (double) createdAt) * 100.0) / 100.0;
    }

    public SpendLimitDraft copy() {
        return new SpendLimitDraft(code, title, createdAt, ceiling, weight, budget, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

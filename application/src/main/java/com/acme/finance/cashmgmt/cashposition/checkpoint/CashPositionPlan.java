package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.text.Text;

/** One cash position plan, with what the planners need to act on it. */
public final class CashPositionPlan {
    private final String code;
    private final String title;
    private final String locale;
    private final double score;
    private final int limit;
    private final String costCenter;
    private final String label;
    private final double floorValue;
    private final boolean pinned;
    private CashPositionPlanStatus status;

    public CashPositionPlan(
            String code,
            String title,
            String locale,
            double score,
            int limit,
            String costCenter,
            String label,
            double floorValue,
            boolean pinned,
            CashPositionPlanStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.score = score;
        this.limit = limit;
        this.costCenter = costCenter;
        this.label = label;
        this.floorValue = floorValue;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLocale() {
        return locale;
    }

    public double getScore() {
        return score;
    }

    public int getLimit() {
        return limit;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getLabel() {
        return label;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isPinned() {
        return pinned;
    }

    public CashPositionPlanStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionPlanStatus status) {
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

    public boolean canMoveTo(CashPositionPlanStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CashPositionPlanStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CashPositionPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "cash position plan", code);
    }

    public double effectiveTotal() {
        return Math.round(score * floorValue * 100.0) / 100.0;
    }

    public CashPositionPlan copy() {
        return new CashPositionPlan(code, title, locale, score, limit, costCenter, label, floorValue, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}

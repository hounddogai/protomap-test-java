package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.text.Text;

/** A adaptive right of use plan as the right of use team keeps it. */
public final class AdaptiveRightOfUsePlan {
    private final String code;
    private final String title;
    private final String name;
    private final double rate;
    private final double discount;
    private final int limit;
    private AdaptiveRightOfUsePlanStatus status;

    public AdaptiveRightOfUsePlan(
            String code,
            String title,
            String name,
            double rate,
            double discount,
            int limit,
            AdaptiveRightOfUsePlanStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.rate = rate;
        this.discount = discount;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public double getRate() {
        return rate;
    }

    public double getDiscount() {
        return discount;
    }

    public int getLimit() {
        return limit;
    }

    public AdaptiveRightOfUsePlanStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveRightOfUsePlanStatus status) {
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

    public boolean canMoveTo(AdaptiveRightOfUsePlanStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AdaptiveRightOfUsePlanStatus.IN_REVIEW;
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
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AdaptiveRightOfUsePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive right of use plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedValue() {
        return Math.round(discount * (double) limit * 100.0) / 100.0;
    }

    public AdaptiveRightOfUsePlan copy() {
        return new AdaptiveRightOfUsePlan(code, title, name, rate, discount, limit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

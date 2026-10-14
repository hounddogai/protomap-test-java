package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.text.Text;

/** One right of use variance, with what the planners need to act on it. */
public final class RightOfUseVariance {
    private final String code;
    private final String title;
    private final String description;
    private final String name;
    private final double cost;
    private final String reviewer;
    private RightOfUseVarianceStatus status;

    public RightOfUseVariance(
            String code,
            String title,
            String description,
            String name,
            double cost,
            String reviewer,
            RightOfUseVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.name = name;
        this.cost = cost;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public String getReviewer() {
        return reviewer;
    }

    public RightOfUseVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseVarianceStatus status) {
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

    public boolean canMoveTo(RightOfUseVarianceStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RightOfUseVarianceStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == RightOfUseVarianceStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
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

    public void moveTo(RightOfUseVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return cost;
    }

    public RightOfUseVariance copy() {
        return new RightOfUseVariance(code, title, description, name, cost, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

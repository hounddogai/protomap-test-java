package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.text.Text;

/** One collateral target, with what the planners need to act on it. */
public final class CollateralTarget {
    private final String code;
    private final String title;
    private final boolean visible;
    private int version;
    private int startsAt;
    private final String description;
    private final double budget;
    private CollateralTargetStatus status;

    public CollateralTarget(
            String code,
            String title,
            boolean visible,
            int version,
            int startsAt,
            String description,
            double budget,
            CollateralTargetStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.version = version;
        this.startsAt = startsAt;
        this.description = description;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getDescription() {
        return description;
    }

    public double getBudget() {
        return budget;
    }

    public CollateralTargetStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralTargetStatus status) {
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

    public boolean canMoveTo(CollateralTargetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == CollateralTargetStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CollateralTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedLoad() {
        return Math.round((budget + (double) startsAt) * 100.0) / 100.0;
    }

    public CollateralTarget copy() {
        return new CollateralTarget(code, title, visible, version, startsAt, description, budget, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

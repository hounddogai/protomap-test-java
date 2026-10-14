package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.text.Text;

/** One manual limit breach group, with what the planners need to act on it. */
public final class ManualLimitBreachGroup {
    private String code;
    private String title;
    private final double cost;
    private final double budget;
    private String ownerId;
    private ManualLimitBreachGroupStatus status;

    public ManualLimitBreachGroup(
            String code,
            String title,
            double cost,
            double budget,
            String ownerId,
            ManualLimitBreachGroupStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.budget = budget;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getCost() {
        return cost;
    }

    public double getBudget() {
        return budget;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public ManualLimitBreachGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ManualLimitBreachGroupStatus status) {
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

    public boolean canMoveTo(ManualLimitBreachGroupStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ManualLimitBreachGroupStatus.GRANTED || next == ManualLimitBreachGroupStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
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

    public void moveTo(ManualLimitBreachGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual limit breach group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual limit breach group", code);
    }

    public double weightedValue() {
        return Math.round((cost + budget) * 100.0) / 100.0;
    }

    public ManualLimitBreachGroup copy() {
        return new ManualLimitBreachGroup(code, title, cost, budget, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.text.Text;

/** A template policy as the template team keeps it. */
public final class TemplatePolicy {
    private String code;
    private String name;
    private final String ownerId;
    private final boolean active;
    private final double cost;
    private final String source;
    private final double budget;
    private final double amount;
    private int limit;
    private TemplatePolicyStatus status;

    public TemplatePolicy(
            String code,
            String name,
            String ownerId,
            boolean active,
            double cost,
            String source,
            double budget,
            double amount,
            int limit,
            TemplatePolicyStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.active = active;
        this.cost = cost;
        this.source = source;
        this.budget = budget;
        this.amount = amount;
        this.limit = limit;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isActive() {
        return active;
    }

    public double getCost() {
        return cost;
    }

    public String getSource() {
        return source;
    }

    public double getBudget() {
        return budget;
    }

    public double getAmount() {
        return amount;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public TemplatePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(TemplatePolicyStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplatePolicyStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == TemplatePolicyStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplatePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedExposure() {
        return Math.round((budget - (double) limit) * 100.0) / 100.0;
    }

    public TemplatePolicy copy() {
        return new TemplatePolicy(code, name, ownerId, active, cost, source, budget, amount, limit, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

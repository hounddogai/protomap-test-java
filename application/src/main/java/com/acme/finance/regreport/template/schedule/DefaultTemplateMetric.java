package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a default template metric and its current status. */
public final class DefaultTemplateMetric {
    private String code;
    private final String name;
    private double maximum;
    private final List<String> tags;
    private double budget;
    private final double amount;
    private String region;
    private DefaultTemplateMetricStatus status;

    public DefaultTemplateMetric(
            String code,
            String name,
            double maximum,
            List<String> tags,
            double budget,
            double amount,
            String region,
            DefaultTemplateMetricStatus status) {
        this.code = code;
        this.name = name;
        this.maximum = maximum;
        this.tags = tags;
        this.budget = budget;
        this.amount = amount;
        this.region = region;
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

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getAmount() {
        return amount;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public DefaultTemplateMetricStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultTemplateMetricStatus status) {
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

    public boolean canMoveTo(DefaultTemplateMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == DefaultTemplateMetricStatus.SCHEDULED || next == DefaultTemplateMetricStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == DefaultTemplateMetricStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == DefaultTemplateMetricStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DefaultTemplateMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default template metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedLoad() {
        return Math.round((budget - amount) * 100.0) / 100.0;
    }

    public DefaultTemplateMetric copy() {
        return new DefaultTemplateMetric(code, name, maximum, tags, budget, amount, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}

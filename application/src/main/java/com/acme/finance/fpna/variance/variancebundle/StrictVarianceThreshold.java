package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One strict variance threshold, with what the planners need to act on it. */
public final class StrictVarianceThreshold {
    private String code;
    private String name;
    private final boolean active;
    private final Map<String, String> attributes;
    private final String channel;
    private final double minimum;
    private final String category;
    private double budget;
    private double score;
    private StrictVarianceThresholdStatus status;

    public StrictVarianceThreshold(
            String code,
            String name,
            boolean active,
            Map<String, String> attributes,
            String channel,
            double minimum,
            String category,
            double budget,
            double score,
            StrictVarianceThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.active = active;
        this.attributes = attributes;
        this.channel = channel;
        this.minimum = minimum;
        this.category = category;
        this.budget = budget;
        this.score = score;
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

    public boolean isActive() {
        return active;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getChannel() {
        return channel;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getCategory() {
        return category;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public StrictVarianceThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(StrictVarianceThresholdStatus status) {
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

    public boolean canMoveTo(StrictVarianceThresholdStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == StrictVarianceThresholdStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == StrictVarianceThresholdStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(StrictVarianceThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict variance threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double weightedExposure() {
        return Math.round((budget - minimum) * 100.0) / 100.0;
    }

    public StrictVarianceThreshold copy() {
        return new StrictVarianceThreshold(
                code,
                name,
                active,
                attributes,
                channel,
                minimum,
                category,
                budget,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One policy breach milestone, with what the planners need to act on it. */
public final class PolicyBreachMilestone {
    private final String code;
    private final String title;
    private final String unit;
    private final double threshold;
    private final double rate;
    private final boolean archived;
    private final boolean active;
    private final List<String> tags;
    private PolicyBreachMilestoneStatus status;

    public PolicyBreachMilestone(
            String code,
            String title,
            String unit,
            double threshold,
            double rate,
            boolean archived,
            boolean active,
            List<String> tags,
            PolicyBreachMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.unit = unit;
        this.threshold = threshold;
        this.rate = rate;
        this.archived = archived;
        this.active = active;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getUnit() {
        return unit;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getRate() {
        return rate;
    }

    public boolean isArchived() {
        return archived;
    }

    public boolean isActive() {
        return active;
    }

    public List<String> getTags() {
        return tags;
    }

    public PolicyBreachMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachMilestoneStatus status) {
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

    public boolean canMoveTo(PolicyBreachMilestoneStatus next) {
        switch (status) {
            case NEW -> {
                return next == PolicyBreachMilestoneStatus.QUEUED || next == PolicyBreachMilestoneStatus.FAILED;
            }
            case QUEUED -> {
                return next == PolicyBreachMilestoneStatus.RUNNING || next == PolicyBreachMilestoneStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == PolicyBreachMilestoneStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round((threshold + rate) * 100.0) / 100.0;
    }

    public PolicyBreachMilestone copy() {
        return new PolicyBreachMilestone(code, title, unit, threshold, rate, archived, active, tags, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

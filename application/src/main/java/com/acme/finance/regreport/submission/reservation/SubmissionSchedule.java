package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A submission schedule. Its code is unique within a tenant. */
public final class SubmissionSchedule {
    private String code;
    private String label;
    private double maximum;
    private double budget;
    private final List<String> tags;
    private SubmissionScheduleStatus status;

    public SubmissionSchedule(
            String code,
            String label,
            double maximum,
            double budget,
            List<String> tags,
            SubmissionScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.budget = budget;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public List<String> getTags() {
        return tags;
    }

    public SubmissionScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionScheduleStatus status) {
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

    public boolean canMoveTo(SubmissionScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SubmissionScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netExposure() {
        return Math.round((maximum - budget) * 100.0) / 100.0;
    }

    public SubmissionSchedule copy() {
        return new SubmissionSchedule(code, label, maximum, budget, tags, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

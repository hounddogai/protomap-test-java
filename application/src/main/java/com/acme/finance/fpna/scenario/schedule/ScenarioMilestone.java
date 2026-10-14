package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.text.Text;

/** A scenario milestone. Its code is unique within a tenant. */
public final class ScenarioMilestone {
    private final String code;
    private final String label;
    private final double minimum;
    private final double margin;
    private final double taxRate;
    private ScenarioMilestoneStatus status;

    public ScenarioMilestone(
            String code,
            String label,
            double minimum,
            double margin,
            double taxRate,
            ScenarioMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.margin = margin;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getMargin() {
        return margin;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public ScenarioMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioMilestoneStatus status) {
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

    public boolean canMoveTo(ScenarioMilestoneStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ScenarioMilestoneStatus.RUNNING || next == ScenarioMilestoneStatus.FAILED;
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
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScenarioMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedTotal() {
        return Math.round(minimum * taxRate * 100.0) / 100.0;
    }

    public ScenarioMilestone copy() {
        return new ScenarioMilestone(code, label, minimum, margin, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

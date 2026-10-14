package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.text.Text;

/** A weighted scenario cycle. Its code is unique within a tenant. */
public final class WeightedScenarioCycle {
    private String code;
    private String label;
    private final boolean approved;
    private final int tenorDays;
    private final String source;
    private WeightedScenarioCycleStatus status;

    public WeightedScenarioCycle(
            String code,
            String label,
            boolean approved,
            int tenorDays,
            String source,
            WeightedScenarioCycleStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.tenorDays = tenorDays;
        this.source = source;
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

    public boolean isApproved() {
        return approved;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getSource() {
        return source;
    }

    public WeightedScenarioCycleStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedScenarioCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedScenarioCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == WeightedScenarioCycleStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == WeightedScenarioCycleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(WeightedScenarioCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted scenario cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) tenorDays;
    }

    public WeightedScenarioCycle copy() {
        return new WeightedScenarioCycle(code, label, approved, tenorDays, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

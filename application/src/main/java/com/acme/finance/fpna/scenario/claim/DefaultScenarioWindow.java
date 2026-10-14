package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.text.Text;

/** The record of a default scenario window and its current status. */
public final class DefaultScenarioWindow {
    private String code;
    private final String name;
    private int priority;
    private final double taxRate;
    private final boolean visible;
    private String source;
    private final int attempts;
    private DefaultScenarioWindowStatus status;

    public DefaultScenarioWindow(
            String code,
            String name,
            int priority,
            double taxRate,
            boolean visible,
            String source,
            int attempts,
            DefaultScenarioWindowStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.taxRate = taxRate;
        this.visible = visible;
        this.source = source;
        this.attempts = attempts;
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

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getAttempts() {
        return attempts;
    }

    public DefaultScenarioWindowStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultScenarioWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultScenarioWindowStatus next) {
        switch (status) {
            case IDLE -> {
                return next == DefaultScenarioWindowStatus.READY || next == DefaultScenarioWindowStatus.STOPPED;
            }
            case WARMING -> {
                return next == DefaultScenarioWindowStatus.READY || next == DefaultScenarioWindowStatus.STOPPED;
            }
            case READY -> {
                return next == DefaultScenarioWindowStatus.DRAINING || next == DefaultScenarioWindowStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultScenarioWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default scenario window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netLoad() {
        return Math.round((double) attempts * taxRate * 100.0) / 100.0;
    }

    public DefaultScenarioWindow copy() {
        return new DefaultScenarioWindow(code, name, priority, taxRate, visible, source, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

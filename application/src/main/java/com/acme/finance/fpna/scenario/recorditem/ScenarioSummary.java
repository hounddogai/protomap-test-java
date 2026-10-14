package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.text.Text;

/** A scenario summary as the scenario team keeps it. */
public final class ScenarioSummary {
    private String code;
    private String name;
    private final double exposure;
    private double amount;
    private final int limit;
    private final double fxRate;
    private ScenarioSummaryStatus status;

    public ScenarioSummary(
            String code,
            String name,
            double exposure,
            double amount,
            int limit,
            double fxRate,
            ScenarioSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.amount = amount;
        this.limit = limit;
        this.fxRate = fxRate;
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

    public double getExposure() {
        return exposure;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getLimit() {
        return limit;
    }

    public double getFxRate() {
        return fxRate;
    }

    public ScenarioSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioSummaryStatus status) {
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

    public boolean canMoveTo(ScenarioSummaryStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ScenarioSummaryStatus.DRAINING;
            }
            case READY -> {
                return next == ScenarioSummaryStatus.DRAINING || next == ScenarioSummaryStatus.STOPPED;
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

    public void moveTo(ScenarioSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scenario summary", code);
    }

    public double netExposure() {
        return Math.round(((double) limit - fxRate) * 100.0) / 100.0;
    }

    public ScenarioSummary copy() {
        return new ScenarioSummary(code, name, exposure, amount, limit, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

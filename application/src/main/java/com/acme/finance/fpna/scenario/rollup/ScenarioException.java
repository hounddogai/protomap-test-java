package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.text.Text;

/** One scenario exception, with what the planners need to act on it. */
public final class ScenarioException {
    private final String code;
    private String title;
    private double principal;
    private String currency;
    private final double threshold;
    private ScenarioExceptionStatus status;

    public ScenarioException(
            String code,
            String title,
            double principal,
            String currency,
            double threshold,
            ScenarioExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.currency = currency;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getThreshold() {
        return threshold;
    }

    public ScenarioExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioExceptionStatus status) {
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

    public boolean canMoveTo(ScenarioExceptionStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ScenarioExceptionStatus.DRAINING;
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

    public void moveTo(ScenarioExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scenario exception", code);
    }

    public double adjustedLoad() {
        return Math.round((threshold - principal) * 100.0) / 100.0;
    }

    public ScenarioException copy() {
        return new ScenarioException(code, title, principal, currency, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

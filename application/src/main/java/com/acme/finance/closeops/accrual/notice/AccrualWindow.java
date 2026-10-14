package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One accrual window, with what the planners need to act on it. */
public final class AccrualWindow {
    private String code;
    private final String title;
    private double cost;
    private final Map<String, String> attributes;
    private final int windowDays;
    private final String locale;
    private int sequence;
    private final String source;
    private final int attempts;
    private AccrualWindowStatus status;

    public AccrualWindow(
            String code,
            String title,
            double cost,
            Map<String, String> attributes,
            int windowDays,
            String locale,
            int sequence,
            String source,
            int attempts,
            AccrualWindowStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.attributes = attributes;
        this.windowDays = windowDays;
        this.locale = locale;
        this.sequence = sequence;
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

    public String getTitle() {
        return title;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getLocale() {
        return locale;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getSource() {
        return source;
    }

    public int getAttempts() {
        return attempts;
    }

    public AccrualWindowStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualWindowStatus status) {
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

    public boolean canMoveTo(AccrualWindowStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == AccrualWindowStatus.RUNNING || next == AccrualWindowStatus.DONE;
            }
            case RUNNING -> {
                return next == AccrualWindowStatus.DONE;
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

    public void moveTo(AccrualWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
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

    public double netExposure() {
        return Math.round(((double) sequence + (double) attempts) * 100.0) / 100.0;
    }

    public AccrualWindow copy() {
        return new AccrualWindow(code, title, cost, attributes, windowDays, locale, sequence, source, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}

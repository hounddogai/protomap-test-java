package com.acme.finance.cashmgmt.cashposition.forecast;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A cash position forecast as the cash position team keeps it. */
public final class CashPositionForecast {
    private String code;
    private String title;
    private final boolean archived;
    private final double margin;
    private String reviewer;
    private String channel;
    private final double principal;
    private final Map<String, String> attributes;
    private CashPositionForecastStatus status;

    public CashPositionForecast(
            String code,
            String title,
            boolean archived,
            double margin,
            String reviewer,
            String channel,
            double principal,
            Map<String, String> attributes,
            CashPositionForecastStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.margin = margin;
        this.reviewer = reviewer;
        this.channel = channel;
        this.principal = principal;
        this.attributes = attributes;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getMargin() {
        return margin;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getPrincipal() {
        return principal;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public CashPositionForecastStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionForecastStatus status) {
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

    public boolean canMoveTo(CashPositionForecastStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == CashPositionForecastStatus.RUNNING || next == CashPositionForecastStatus.FAILED;
            }
            case RUNNING -> {
                return next == CashPositionForecastStatus.DONE;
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

    public void moveTo(CashPositionForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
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

    public double netValue() {
        return Math.round(principal * margin * 100.0) / 100.0;
    }

    public CashPositionForecast copy() {
        return new CashPositionForecast(
                code,
                title,
                archived,
                margin,
                reviewer,
                channel,
                principal,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

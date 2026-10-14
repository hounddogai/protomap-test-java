package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One capital call override, with what the planners need to act on it. */
public final class CapitalCallOverride {
    private String code;
    private String title;
    private String reviewer;
    private String source;
    private final String currency;
    private final boolean archived;
    private final int priority;
    private final Map<String, String> attributes;
    private int revision;
    private final double discount;
    private final String fiscalPeriod;
    private CapitalCallOverrideStatus status;

    public CapitalCallOverride(
            String code,
            String title,
            String reviewer,
            String source,
            String currency,
            boolean archived,
            int priority,
            Map<String, String> attributes,
            int revision,
            double discount,
            String fiscalPeriod,
            CapitalCallOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.source = source;
        this.currency = currency;
        this.archived = archived;
        this.priority = priority;
        this.attributes = attributes;
        this.revision = revision;
        this.discount = discount;
        this.fiscalPeriod = fiscalPeriod;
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

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getCurrency() {
        return currency;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getPriority() {
        return priority;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getDiscount() {
        return discount;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public CapitalCallOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallOverrideStatus status) {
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

    public boolean canMoveTo(CapitalCallOverrideStatus next) {
        switch (status) {
            case NEW -> {
                return next == CapitalCallOverrideStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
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
                return next == CapitalCallOverrideStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "capital call override", code);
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
        return Math.round(((double) revision - (double) priority) * 100.0) / 100.0;
    }

    public CapitalCallOverride copy() {
        return new CapitalCallOverride(
                code,
                title,
                reviewer,
                source,
                currency,
                archived,
                priority,
                attributes,
                revision,
                discount,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

package com.acme.finance.cashmgmt.pool.poolbudget;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a primary pool budget and its current status. */
public final class PrimaryPoolBudget {
    private final String code;
    private final String title;
    private final String summary;
    private final boolean archived;
    private final double ratio;
    private final double score;
    private final Map<String, String> attributes;
    private final String country;
    private PrimaryPoolBudgetStatus status;

    public PrimaryPoolBudget(
            String code,
            String title,
            String summary,
            boolean archived,
            double ratio,
            double score,
            Map<String, String> attributes,
            String country,
            PrimaryPoolBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.archived = archived;
        this.ratio = ratio;
        this.score = score;
        this.attributes = attributes;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getRatio() {
        return ratio;
    }

    public double getScore() {
        return score;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCountry() {
        return country;
    }

    public PrimaryPoolBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryPoolBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryPoolBudgetStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PrimaryPoolBudgetStatus.VALIDATED || next == PrimaryPoolBudgetStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == PrimaryPoolBudgetStatus.PUBLISHED || next == PrimaryPoolBudgetStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PrimaryPoolBudgetStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryPoolBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary pool budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "primary pool budget", code);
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

    public double effectiveVolume() {
        return Math.round((score - ratio) * 100.0) / 100.0;
    }

    public PrimaryPoolBudget copy() {
        return new PrimaryPoolBudget(code, title, summary, archived, ratio, score, attributes, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

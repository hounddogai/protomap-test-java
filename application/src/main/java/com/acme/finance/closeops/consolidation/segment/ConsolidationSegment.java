package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.text.Text;

/** A consolidation segment. Its code is unique within a tenant. */
public final class ConsolidationSegment {
    private String code;
    private final String name;
    private final String locale;
    private String summary;
    private final String category;
    private final String notes;
    private final String country;
    private final boolean active;
    private final double score;
    private ConsolidationSegmentStatus status;

    public ConsolidationSegment(
            String code,
            String name,
            String locale,
            String summary,
            String category,
            String notes,
            String country,
            boolean active,
            double score,
            ConsolidationSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.locale = locale;
        this.summary = summary;
        this.category = category;
        this.notes = notes;
        this.country = country;
        this.active = active;
        this.score = score;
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

    public String getLocale() {
        return locale;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getCategory() {
        return category;
    }

    public String getNotes() {
        return notes;
    }

    public String getCountry() {
        return country;
    }

    public boolean isActive() {
        return active;
    }

    public double getScore() {
        return score;
    }

    public ConsolidationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationSegmentStatus status) {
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

    public boolean canMoveTo(ConsolidationSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ConsolidationSegmentStatus.PUBLISHED || next == ConsolidationSegmentStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return score;
    }

    public ConsolidationSegment copy() {
        return new ConsolidationSegment(code, name, locale, summary, category, notes, country, active, score, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}

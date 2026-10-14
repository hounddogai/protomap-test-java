package com.acme.finance.credit.covenant.audit;

import com.acme.finance.kit.text.Text;

/** A covenant draft. Its code is unique within a tenant. */
public final class CovenantDraft {
    private String code;
    private String title;
    private String locale;
    private final String description;
    private final String notes;
    private final int quantity;
    private final double rate;
    private final double margin;
    private int createdAt;
    private final String segment;
    private final int valueDate;
    private CovenantDraftStatus status;

    public CovenantDraft(
            String code,
            String title,
            String locale,
            String description,
            String notes,
            int quantity,
            double rate,
            double margin,
            int createdAt,
            String segment,
            int valueDate,
            CovenantDraftStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.description = description;
        this.notes = notes;
        this.quantity = quantity;
        this.rate = rate;
        this.margin = margin;
        this.createdAt = createdAt;
        this.segment = segment;
        this.valueDate = valueDate;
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

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getDescription() {
        return description;
    }

    public String getNotes() {
        return notes;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getRate() {
        return rate;
    }

    public double getMargin() {
        return margin;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSegment() {
        return segment;
    }

    public int getValueDate() {
        return valueDate;
    }

    public CovenantDraftStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantDraftStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CovenantDraftStatus.RESOLVED || next == CovenantDraftStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CovenantDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedVolume() {
        return Math.round(((double) valueDate - (double) createdAt) * 100.0) / 100.0;
    }

    public CovenantDraft copy() {
        return new CovenantDraft(
                code,
                title,
                locale,
                description,
                notes,
                quantity,
                rate,
                margin,
                createdAt,
                segment,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}

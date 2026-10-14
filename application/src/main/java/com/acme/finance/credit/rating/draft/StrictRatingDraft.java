package com.acme.finance.credit.rating.draft;

import com.acme.finance.kit.text.Text;

/** The record of a strict rating draft and its current status. */
public final class StrictRatingDraft {
    private final String code;
    private final String label;
    private final int valueDate;
    private final String contactEmail;
    private final double cost;
    private final String name;
    private final String category;
    private final double amount;
    private final int bookingDate;
    private final boolean visible;
    private final String source;
    private StrictRatingDraftStatus status;

    public StrictRatingDraft(
            String code,
            String label,
            int valueDate,
            String contactEmail,
            double cost,
            String name,
            String category,
            double amount,
            int bookingDate,
            boolean visible,
            String source,
            StrictRatingDraftStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.contactEmail = contactEmail;
        this.cost = cost;
        this.name = name;
        this.category = category;
        this.amount = amount;
        this.bookingDate = bookingDate;
        this.visible = visible;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getCost() {
        return cost;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getSource() {
        return source;
    }

    public StrictRatingDraftStatus getStatus() {
        return status;
    }

    public void setStatus(StrictRatingDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictRatingDraftStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StrictRatingDraftStatus.GRANTED || next == StrictRatingDraftStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == StrictRatingDraftStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictRatingDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict rating draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedExposure() {
        return Math.round(((double) bookingDate + cost) * 100.0) / 100.0;
    }

    public StrictRatingDraft copy() {
        return new StrictRatingDraft(
                code,
                label,
                valueDate,
                contactEmail,
                cost,
                name,
                category,
                amount,
                bookingDate,
                visible,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a receipt estimate and its current status. */
public final class ReceiptEstimate {
    private final String code;
    private String title;
    private int startsAt;
    private final double exposure;
    private int bookingDate;
    private final boolean archived;
    private final int valueDate;
    private final List<String> tags;
    private String label;
    private final boolean approved;
    private final String category;
    private ReceiptEstimateStatus status;

    public ReceiptEstimate(
            String code,
            String title,
            int startsAt,
            double exposure,
            int bookingDate,
            boolean archived,
            int valueDate,
            List<String> tags,
            String label,
            boolean approved,
            String category,
            ReceiptEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.exposure = exposure;
        this.bookingDate = bookingDate;
        this.archived = archived;
        this.valueDate = valueDate;
        this.tags = tags;
        this.label = label;
        this.approved = approved;
        this.category = category;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getExposure() {
        return exposure;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getValueDate() {
        return valueDate;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCategory() {
        return category;
    }

    public ReceiptEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptEstimateStatus status) {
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

    public boolean canMoveTo(ReceiptEstimateStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ReceiptEstimateStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == ReceiptEstimateStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ReceiptEstimateStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round(((double) startsAt - (double) bookingDate) * 100.0) / 100.0;
    }

    public ReceiptEstimate copy() {
        return new ReceiptEstimate(
                code,
                title,
                startsAt,
                exposure,
                bookingDate,
                archived,
                valueDate,
                tags,
                label,
                approved,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

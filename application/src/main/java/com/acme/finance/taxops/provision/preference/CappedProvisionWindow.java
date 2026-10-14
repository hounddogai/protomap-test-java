package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a capped provision window and its current status. */
public final class CappedProvisionWindow {
    private final String code;
    private String title;
    private String category;
    private final int tenorDays;
    private final boolean pinned;
    private final int batchSize;
    private int valueDate;
    private final int bookingDate;
    private final List<String> tags;
    private CappedProvisionWindowStatus status;

    public CappedProvisionWindow(
            String code,
            String title,
            String category,
            int tenorDays,
            boolean pinned,
            int batchSize,
            int valueDate,
            int bookingDate,
            List<String> tags,
            CappedProvisionWindowStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.tenorDays = tenorDays;
        this.pinned = pinned;
        this.batchSize = batchSize;
        this.valueDate = valueDate;
        this.bookingDate = bookingDate;
        this.tags = tags;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public List<String> getTags() {
        return tags;
    }

    public CappedProvisionWindowStatus getStatus() {
        return status;
    }

    public void setStatus(CappedProvisionWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedProvisionWindowStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CappedProvisionWindowStatus.REJECTED || next == CappedProvisionWindowStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedProvisionWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped provision window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capped provision window", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedLoad() {
        return Math.round(((double) valueDate - (double) batchSize) * 100.0) / 100.0;
    }

    public CappedProvisionWindow copy() {
        return new CappedProvisionWindow(
                code,
                title,
                category,
                tenorDays,
                pinned,
                batchSize,
                valueDate,
                bookingDate,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

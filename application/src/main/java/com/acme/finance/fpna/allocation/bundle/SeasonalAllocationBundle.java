package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.text.Text;

/** One seasonal allocation bundle, with what the planners need to act on it. */
public final class SeasonalAllocationBundle {
    private final String code;
    private String label;
    private final double amount;
    private final String locale;
    private int revision;
    private final boolean approved;
    private final int windowDays;
    private final String source;
    private int bookingDate;
    private final double discount;
    private SeasonalAllocationBundleStatus status;

    public SeasonalAllocationBundle(
            String code,
            String label,
            double amount,
            String locale,
            int revision,
            boolean approved,
            int windowDays,
            String source,
            int bookingDate,
            double discount,
            SeasonalAllocationBundleStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.locale = locale;
        this.revision = revision;
        this.approved = approved;
        this.windowDays = windowDays;
        this.source = source;
        this.bookingDate = bookingDate;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getAmount() {
        return amount;
    }

    public String getLocale() {
        return locale;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getSource() {
        return source;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getDiscount() {
        return discount;
    }

    public SeasonalAllocationBundleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalAllocationBundleStatus status) {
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

    public boolean canMoveTo(SeasonalAllocationBundleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SeasonalAllocationBundleStatus.REJECTED || next == SeasonalAllocationBundleStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == SeasonalAllocationBundleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SeasonalAllocationBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal allocation bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedTotal() {
        return Math.round(((double) bookingDate - amount) * 100.0) / 100.0;
    }

    public SeasonalAllocationBundle copy() {
        return new SeasonalAllocationBundle(
                code,
                label,
                amount,
                locale,
                revision,
                approved,
                windowDays,
                source,
                bookingDate,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}

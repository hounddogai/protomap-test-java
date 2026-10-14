package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.text.Text;

/** The record of a strict driver window and its current status. */
public final class StrictDriverWindow {
    private final String code;
    private final String title;
    private final double principal;
    private int startsAt;
    private int revision;
    private final int bookingDate;
    private final double discount;
    private final double weight;
    private StrictDriverWindowStatus status;

    public StrictDriverWindow(
            String code,
            String title,
            double principal,
            int startsAt,
            int revision,
            int bookingDate,
            double discount,
            double weight,
            StrictDriverWindowStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.startsAt = startsAt;
        this.revision = revision;
        this.bookingDate = bookingDate;
        this.discount = discount;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getDiscount() {
        return discount;
    }

    public double getWeight() {
        return weight;
    }

    public StrictDriverWindowStatus getStatus() {
        return status;
    }

    public void setStatus(StrictDriverWindowStatus status) {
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

    public boolean canMoveTo(StrictDriverWindowStatus next) {
        switch (status) {
            case NEW -> {
                return next == StrictDriverWindowStatus.DONE || next == StrictDriverWindowStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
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
                return next == StrictDriverWindowStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(StrictDriverWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict driver window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netLoad() {
        return Math.round(weight * discount * 100.0) / 100.0;
    }

    public StrictDriverWindow copy() {
        return new StrictDriverWindow(
                code,
                title,
                principal,
                startsAt,
                revision,
                bookingDate,
                discount,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

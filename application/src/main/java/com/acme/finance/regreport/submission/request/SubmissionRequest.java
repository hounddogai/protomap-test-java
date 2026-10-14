package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.text.Text;

/** The record of a submission request and its current status. */
public final class SubmissionRequest {
    private final String code;
    private String title;
    private String phone;
    private final int graceDays;
    private final double amount;
    private int windowDays;
    private int endsAt;
    private String counterparty;
    private final double floorValue;
    private SubmissionRequestStatus status;

    public SubmissionRequest(
            String code,
            String title,
            String phone,
            int graceDays,
            double amount,
            int windowDays,
            int endsAt,
            String counterparty,
            double floorValue,
            SubmissionRequestStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.graceDays = graceDays;
        this.amount = amount;
        this.windowDays = windowDays;
        this.endsAt = endsAt;
        this.counterparty = counterparty;
        this.floorValue = floorValue;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getAmount() {
        return amount;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public SubmissionRequestStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionRequestStatus status) {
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

    public boolean canMoveTo(SubmissionRequestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SubmissionRequestStatus.REOPENED;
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
                return next == SubmissionRequestStatus.REOPENED;
            }
            case REOPENED -> {
                return next == SubmissionRequestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SubmissionRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "submission request", code);
    }

    public double weightedTotal() {
        return Math.round(floorValue * amount * 100.0) / 100.0;
    }

    public SubmissionRequest copy() {
        return new SubmissionRequest(
                code,
                title,
                phone,
                graceDays,
                amount,
                windowDays,
                endsAt,
                counterparty,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

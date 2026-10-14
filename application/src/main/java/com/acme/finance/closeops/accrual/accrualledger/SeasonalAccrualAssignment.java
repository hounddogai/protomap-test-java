package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.text.Text;

/** One seasonal accrual assignment, with what the planners need to act on it. */
public final class SeasonalAccrualAssignment {
    private final String code;
    private String title;
    private final double exposure;
    private String contactEmail;
    private final double budget;
    private int bookingDate;
    private final int durationMinutes;
    private SeasonalAccrualAssignmentStatus status;

    public SeasonalAccrualAssignment(
            String code,
            String title,
            double exposure,
            String contactEmail,
            double budget,
            int bookingDate,
            int durationMinutes,
            SeasonalAccrualAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.contactEmail = contactEmail;
        this.budget = budget;
        this.bookingDate = bookingDate;
        this.durationMinutes = durationMinutes;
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

    public double getExposure() {
        return exposure;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getBudget() {
        return budget;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public SeasonalAccrualAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalAccrualAssignmentStatus status) {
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

    public boolean canMoveTo(SeasonalAccrualAssignmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == SeasonalAccrualAssignmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalAccrualAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal accrual assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedLoad() {
        return Math.round(((double) bookingDate - (double) durationMinutes) * 100.0) / 100.0;
    }

    public SeasonalAccrualAssignment copy() {
        return new SeasonalAccrualAssignment(
                code,
                title,
                exposure,
                contactEmail,
                budget,
                bookingDate,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

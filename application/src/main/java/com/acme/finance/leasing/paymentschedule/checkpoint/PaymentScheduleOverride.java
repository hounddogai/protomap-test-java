package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One payment schedule override, with what the planners need to act on it. */
public final class PaymentScheduleOverride {
    private final String code;
    private String title;
    private int bookingDate;
    private int revision;
    private int retries;
    private final List<String> tags;
    private String country;
    private PaymentScheduleOverrideStatus status;

    public PaymentScheduleOverride(
            String code,
            String title,
            int bookingDate,
            int revision,
            int retries,
            List<String> tags,
            String country,
            PaymentScheduleOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.revision = revision;
        this.retries = retries;
        this.tags = tags;
        this.country = country;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public PaymentScheduleOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleOverrideStatus status) {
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

    public boolean canMoveTo(PaymentScheduleOverrideStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == PaymentScheduleOverrideStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedExposure() {
        return Math.round(((double) bookingDate - (double) revision) * 100.0) / 100.0;
    }

    public PaymentScheduleOverride copy() {
        return new PaymentScheduleOverride(code, title, bookingDate, revision, retries, tags, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

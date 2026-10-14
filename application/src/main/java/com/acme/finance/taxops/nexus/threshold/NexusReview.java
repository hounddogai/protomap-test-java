package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.text.Text;

/** A nexus review as the nexus team keeps it. */
public final class NexusReview {
    private String code;
    private String name;
    private String segment;
    private final String description;
    private final int bookingDate;
    private double ceiling;
    private final String glAccount;
    private NexusReviewStatus status;

    public NexusReview(
            String code,
            String name,
            String segment,
            String description,
            int bookingDate,
            double ceiling,
            String glAccount,
            NexusReviewStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.description = description;
        this.bookingDate = bookingDate;
        this.ceiling = ceiling;
        this.glAccount = glAccount;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getDescription() {
        return description;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public NexusReviewStatus getStatus() {
        return status;
    }

    public void setStatus(NexusReviewStatus status) {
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

    public boolean canMoveTo(NexusReviewStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(NexusReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveVolume() {
        return Math.round((ceiling + (double) bookingDate) * 100.0) / 100.0;
    }

    public NexusReview copy() {
        return new NexusReview(code, name, segment, description, bookingDate, ceiling, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}

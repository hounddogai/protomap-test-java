package com.acme.finance.leasing.renewal.variance;

import com.acme.finance.kit.text.Text;

/** A renewal request. Its code is unique within a tenant. */
public final class RenewalRequest {
    private String code;
    private String name;
    private final int bookingDate;
    private double score;
    private int createdAt;
    private String externalRef;
    private final String label;
    private final String category;
    private RenewalRequestStatus status;

    public RenewalRequest(
            String code,
            String name,
            int bookingDate,
            double score,
            int createdAt,
            String externalRef,
            String label,
            String category,
            RenewalRequestStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.score = score;
        this.createdAt = createdAt;
        this.externalRef = externalRef;
        this.label = label;
        this.category = category;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getLabel() {
        return label;
    }

    public String getCategory() {
        return category;
    }

    public RenewalRequestStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalRequestStatus status) {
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

    public boolean canMoveTo(RenewalRequestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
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
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RenewalRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "renewal request", code);
    }

    public double weightedVolume() {
        return Math.round((score + (double) createdAt) * 100.0) / 100.0;
    }

    public RenewalRequest copy() {
        return new RenewalRequest(code, name, bookingDate, score, createdAt, externalRef, label, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

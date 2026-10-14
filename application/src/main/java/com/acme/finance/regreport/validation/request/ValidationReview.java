package com.acme.finance.regreport.validation.request;

import com.acme.finance.kit.text.Text;

/** One validation review, with what the planners need to act on it. */
public final class ValidationReview {
    private String code;
    private final String name;
    private final String country;
    private int updatedAt;
    private String segment;
    private final String phone;
    private ValidationReviewStatus status;

    public ValidationReview(
            String code,
            String name,
            String country,
            int updatedAt,
            String segment,
            String phone,
            ValidationReviewStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.updatedAt = updatedAt;
        this.segment = segment;
        this.phone = phone;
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

    public String getCountry() {
        return country;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getPhone() {
        return phone;
    }

    public ValidationReviewStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationReviewStatus status) {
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

    public boolean canMoveTo(ValidationReviewStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ValidationReviewStatus.APPROVED || next == ValidationReviewStatus.REJECTED;
            }
            case APPROVED -> {
                return next == ValidationReviewStatus.REJECTED || next == ValidationReviewStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ValidationReviewStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ValidationReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return (double) updatedAt;
    }

    public ValidationReview copy() {
        return new ValidationReview(code, name, country, updatedAt, segment, phone, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

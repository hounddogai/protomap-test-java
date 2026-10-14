package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.text.Text;

/** A exposure assignment. Its code is unique within a tenant. */
public final class ExposureAssignment {
    private final String code;
    private String label;
    private String phone;
    private final double cost;
    private final String contactEmail;
    private final String category;
    private ExposureAssignmentStatus status;

    public ExposureAssignment(
            String code,
            String label,
            String phone,
            double cost,
            String contactEmail,
            String category,
            ExposureAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.cost = cost;
        this.contactEmail = contactEmail;
        this.category = category;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getCost() {
        return cost;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getCategory() {
        return category;
    }

    public ExposureAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ExposureAssignmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ExposureAssignmentStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == ExposureAssignmentStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ExposureAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return cost;
    }

    public ExposureAssignment copy() {
        return new ExposureAssignment(code, label, phone, cost, contactEmail, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

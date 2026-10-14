package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.text.Text;

/** A weighted credit line target. Its code is unique within a tenant. */
public final class WeightedCreditLineTarget {
    private final String code;
    private String label;
    private int revision;
    private final double weight;
    private final String country;
    private int capacity;
    private final boolean visible;
    private final String locale;
    private final String ownerId;
    private WeightedCreditLineTargetStatus status;

    public WeightedCreditLineTarget(
            String code,
            String label,
            int revision,
            double weight,
            String country,
            int capacity,
            boolean visible,
            String locale,
            String ownerId,
            WeightedCreditLineTargetStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.weight = weight;
        this.country = country;
        this.capacity = capacity;
        this.visible = visible;
        this.locale = locale;
        this.ownerId = ownerId;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getWeight() {
        return weight;
    }

    public String getCountry() {
        return country;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getLocale() {
        return locale;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public WeightedCreditLineTargetStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedCreditLineTargetStatus status) {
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

    public boolean canMoveTo(WeightedCreditLineTargetStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == WeightedCreditLineTargetStatus.PENDING || next == WeightedCreditLineTargetStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedCreditLineTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted credit line target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted credit line target", code);
    }

    public double netTotal() {
        return Math.round(weight * (double) capacity * 100.0) / 100.0;
    }

    public WeightedCreditLineTarget copy() {
        return new WeightedCreditLineTarget(
                code,
                label,
                revision,
                weight,
                country,
                capacity,
                visible,
                locale,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

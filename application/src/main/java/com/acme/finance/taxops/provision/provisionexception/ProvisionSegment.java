package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.text.Text;

/** One provision segment, with what the planners need to act on it. */
public final class ProvisionSegment {
    private final String code;
    private final String title;
    private final String invoiceRef;
    private double weight;
    private final int retries;
    private String description;
    private final String channel;
    private double exposure;
    private ProvisionSegmentStatus status;

    public ProvisionSegment(
            String code,
            String title,
            String invoiceRef,
            double weight,
            int retries,
            String description,
            String channel,
            double exposure,
            ProvisionSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.weight = weight;
        this.retries = retries;
        this.description = description;
        this.channel = channel;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getRetries() {
        return retries;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getChannel() {
        return channel;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public ProvisionSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionSegmentStatus status) {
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

    public boolean canMoveTo(ProvisionSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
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

    public void moveTo(ProvisionSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveTotal() {
        return Math.round((weight + (double) retries) * 100.0) / 100.0;
    }

    public ProvisionSegment copy() {
        return new ProvisionSegment(code, title, invoiceRef, weight, retries, description, channel, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

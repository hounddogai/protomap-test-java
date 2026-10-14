package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.text.Text;

/** A weighted payment schedule checkpoint as the payment schedule team keeps it. */
public final class WeightedPaymentScheduleCheckpoint {
    private final String code;
    private final String label;
    private int revision;
    private String channel;
    private final int sequence;
    private double margin;
    private final double weight;
    private final double floorValue;
    private String contactEmail;
    private final String name;
    private WeightedPaymentScheduleCheckpointStatus status;

    public WeightedPaymentScheduleCheckpoint(
            String code,
            String label,
            int revision,
            String channel,
            int sequence,
            double margin,
            double weight,
            double floorValue,
            String contactEmail,
            String name,
            WeightedPaymentScheduleCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.channel = channel;
        this.sequence = sequence;
        this.margin = margin;
        this.weight = weight;
        this.floorValue = floorValue;
        this.contactEmail = contactEmail;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getSequence() {
        return sequence;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getWeight() {
        return weight;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getName() {
        return name;
    }

    public WeightedPaymentScheduleCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPaymentScheduleCheckpointStatus status) {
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

    public boolean canMoveTo(WeightedPaymentScheduleCheckpointStatus next) {
        switch (status) {
            case NEW -> {
                return next == WeightedPaymentScheduleCheckpointStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == WeightedPaymentScheduleCheckpointStatus.DONE;
            }
            case DONE -> {
                return next == WeightedPaymentScheduleCheckpointStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(WeightedPaymentScheduleCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted payment schedule checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netValue() {
        return Math.round((double) sequence * margin * 100.0) / 100.0;
    }

    public WeightedPaymentScheduleCheckpoint copy() {
        return new WeightedPaymentScheduleCheckpoint(
                code,
                label,
                revision,
                channel,
                sequence,
                margin,
                weight,
                floorValue,
                contactEmail,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

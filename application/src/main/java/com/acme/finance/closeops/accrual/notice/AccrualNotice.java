package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.text.Text;

/** A accrual notice. Its code is unique within a tenant. */
public final class AccrualNotice {
    private final String code;
    private String label;
    private String source;
    private double weight;
    private int graceDays;
    private final String ownerId;
    private int version;
    private AccrualNoticeStatus status;

    public AccrualNotice(
            String code,
            String label,
            String source,
            double weight,
            int graceDays,
            String ownerId,
            int version,
            AccrualNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.weight = weight;
        this.graceDays = graceDays;
        this.ownerId = ownerId;
        this.version = version;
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

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public AccrualNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualNoticeStatus status) {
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

    public boolean canMoveTo(AccrualNoticeStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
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

    public void moveTo(AccrualNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedLoad() {
        return Math.round(((double) version + (double) graceDays) * 100.0) / 100.0;
    }

    public AccrualNotice copy() {
        return new AccrualNotice(code, label, source, weight, graceDays, ownerId, version, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

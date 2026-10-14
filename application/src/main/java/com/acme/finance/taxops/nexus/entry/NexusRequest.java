package com.acme.finance.taxops.nexus.entry;

import com.acme.finance.kit.text.Text;

/** A nexus request. Its code is unique within a tenant. */
public final class NexusRequest {
    private String code;
    private String title;
    private final String externalRef;
    private String notes;
    private int batchSize;
    private final double ceiling;
    private final String phone;
    private NexusRequestStatus status;

    public NexusRequest(
            String code,
            String title,
            String externalRef,
            String notes,
            int batchSize,
            double ceiling,
            String phone,
            NexusRequestStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.notes = notes;
        this.batchSize = batchSize;
        this.ceiling = ceiling;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getPhone() {
        return phone;
    }

    public NexusRequestStatus getStatus() {
        return status;
    }

    public void setStatus(NexusRequestStatus status) {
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

    public boolean canMoveTo(NexusRequestStatus next) {
        switch (status) {
            case NEW -> {
                return next == NexusRequestStatus.RUNNING || next == NexusRequestStatus.DONE;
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
                return next == NexusRequestStatus.DONE || next == NexusRequestStatus.FAILED;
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

    public void moveTo(NexusRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netValue() {
        return Math.round(ceiling * (double) batchSize * 100.0) / 100.0;
    }

    public NexusRequest copy() {
        return new NexusRequest(code, title, externalRef, notes, batchSize, ceiling, phone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

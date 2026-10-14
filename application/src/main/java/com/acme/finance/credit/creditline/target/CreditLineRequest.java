package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.text.Text;

/** A credit line request. Its code is unique within a tenant. */
public final class CreditLineRequest {
    private String code;
    private String title;
    private final boolean pinned;
    private final int capacity;
    private final int batchSize;
    private final double exposure;
    private CreditLineRequestStatus status;

    public CreditLineRequest(
            String code,
            String title,
            boolean pinned,
            int capacity,
            int batchSize,
            double exposure,
            CreditLineRequestStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.capacity = capacity;
        this.batchSize = batchSize;
        this.exposure = exposure;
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

    public boolean isPinned() {
        return pinned;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getExposure() {
        return exposure;
    }

    public CreditLineRequestStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CreditLineRequestStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CreditLineRequestStatus.GRANTED || next == CreditLineRequestStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CreditLineRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netTotal() {
        return Math.round((exposure - (double) batchSize) * 100.0) / 100.0;
    }

    public CreditLineRequest copy() {
        return new CreditLineRequest(code, title, pinned, capacity, batchSize, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

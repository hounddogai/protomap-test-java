package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.text.Text;

/** One reconciliation slot, with what the planners need to act on it. */
public final class ReconciliationSlot {
    private String code;
    private String title;
    private final int graceDays;
    private final int quantity;
    private String contactEmail;
    private final double threshold;
    private int retries;
    private ReconciliationSlotStatus status;

    public ReconciliationSlot(
            String code,
            String title,
            int graceDays,
            int quantity,
            String contactEmail,
            double threshold,
            int retries,
            ReconciliationSlotStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.quantity = quantity;
        this.contactEmail = contactEmail;
        this.threshold = threshold;
        this.retries = retries;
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

    public int getGraceDays() {
        return graceDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public ReconciliationSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationSlotStatus status) {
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

    public boolean canMoveTo(ReconciliationSlotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedVolume() {
        return Math.round(threshold * (double) retries * 100.0) / 100.0;
    }

    public ReconciliationSlot copy() {
        return new ReconciliationSlot(code, title, graceDays, quantity, contactEmail, threshold, retries, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

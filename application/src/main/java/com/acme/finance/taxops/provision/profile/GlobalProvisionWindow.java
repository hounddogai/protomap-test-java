package com.acme.finance.taxops.provision.profile;

import com.acme.finance.kit.text.Text;

/** One global provision window, with what the planners need to act on it. */
public final class GlobalProvisionWindow {
    private String code;
    private String name;
    private String invoiceRef;
    private final boolean active;
    private double margin;
    private final boolean approved;
    private GlobalProvisionWindowStatus status;

    public GlobalProvisionWindow(
            String code,
            String name,
            String invoiceRef,
            boolean active,
            double margin,
            boolean approved,
            GlobalProvisionWindowStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.active = active;
        this.margin = margin;
        this.approved = approved;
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

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public boolean isActive() {
        return active;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public boolean isApproved() {
        return approved;
    }

    public GlobalProvisionWindowStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalProvisionWindowStatus status) {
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

    public boolean canMoveTo(GlobalProvisionWindowStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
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

    public void moveTo(GlobalProvisionWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global provision window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return margin;
    }

    public GlobalProvisionWindow copy() {
        return new GlobalProvisionWindow(code, name, invoiceRef, active, margin, approved, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

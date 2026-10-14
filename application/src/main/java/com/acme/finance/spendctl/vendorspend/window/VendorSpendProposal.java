package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.text.Text;

/** A vendor spend proposal as the vendor spend team keeps it. */
public final class VendorSpendProposal {
    private String code;
    private String title;
    private final boolean approved;
    private final String contactEmail;
    private int version;
    private VendorSpendProposalStatus status;

    public VendorSpendProposal(
            String code,
            String title,
            boolean approved,
            String contactEmail,
            int version,
            VendorSpendProposalStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.contactEmail = contactEmail;
        this.version = version;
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

    public boolean isApproved() {
        return approved;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public VendorSpendProposalStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendProposalStatus status) {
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

    public boolean canMoveTo(VendorSpendProposalStatus next) {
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
                    case REJECTED -> {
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

    public void moveTo(VendorSpendProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "vendor spend proposal", code);
    }

    public double measuredValue() {
        return (double) version;
    }

    public VendorSpendProposal copy() {
        return new VendorSpendProposal(code, title, approved, contactEmail, version, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

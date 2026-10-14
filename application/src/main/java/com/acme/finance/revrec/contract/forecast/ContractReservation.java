package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.text.Text;

/** A contract reservation. Its code is unique within a tenant. */
public final class ContractReservation {
    private String code;
    private final String title;
    private int revision;
    private String region;
    private final double ratio;
    private ContractReservationStatus status;

    public ContractReservation(
            String code,
            String title,
            int revision,
            String region,
            double ratio,
            ContractReservationStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.region = region;
        this.ratio = ratio;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getRatio() {
        return ratio;
    }

    public ContractReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ContractReservationStatus status) {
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

    public boolean canMoveTo(ContractReservationStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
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
                    case DONE, FAILED -> {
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

    public void moveTo(ContractReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netVolume() {
        return Math.round(ratio * (double) revision * 100.0) / 100.0;
    }

    public ContractReservation copy() {
        return new ContractReservation(code, title, revision, region, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}

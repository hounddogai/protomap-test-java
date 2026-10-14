package com.acme.finance.ops.taxopssweeper;

import com.acme.assets.v1.CountFixedAssetsRequest;
import com.acme.assets.v1.FixedAssetQueryServiceGrpc;
import com.acme.contracts.v1.CheckRenewalEligibilityRequest;
import com.acme.contracts.v1.Renewal;
import com.acme.contracts.v1.RenewalValidationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.forms.v1.CloneFormRequest;
import com.acme.forms.v1.Form;
import com.acme.forms.v1.FormServiceGrpc;
import com.acme.lending.v1.Repayment;
import com.acme.lending.v1.RepaymentValidationServiceGrpc;
import com.acme.lending.v1.ScoreRepaymentRequest;
import com.acme.risk.v1.ExposureApprovalServiceGrpc;
import com.acme.risk.v1.GetExposureApprovalStatusRequest;

/** Reads acme.assets.v1.FixedAssetQueryService/CountFixedAssets and hands what it keeps to the target of its kind. */
final class ForwardFixedAssetsStatus {
    private ForwardFixedAssetsStatus() {}

    /** What the job keeps of each CountFixedAssets response. */
    record Snapshot(String status, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Target {
        void send(Snapshot snapshot);
    }

    /** Sends snapshots to acme.risk.v1.ExposureApprovalService. */
    static final class ExposureApprovalTarget implements Target {
        private final ExposureApprovalServiceGrpc.ExposureApprovalServiceBlockingStub stub;

        ExposureApprovalTarget(ChannelRegistry channels) {
            this.stub = ExposureApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.ExposureApprovalService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.getExposureApprovalStatus(GetExposureApprovalStatusRequest.newBuilder()
                    .setExposureId(snapshot.status())
                    .build());
        }
    }

    /** Sends snapshots to acme.forms.v1.FormService. */
    static final class FormTarget implements Target {
        private final FormServiceGrpc.FormServiceBlockingStub stub;

        FormTarget(ChannelRegistry channels) {
            this.stub = FormServiceGrpc.newBlockingStub(channels.lookup("acme.forms.v1.FormService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.cloneForm(CloneFormRequest.newBuilder()
                    .setForm(Form.newBuilder().setFormId(snapshot.correlationId()))
                    .build());
        }
    }

    /** Sends snapshots to acme.lending.v1.RepaymentValidationService. */
    static final class RepaymentValidationTarget implements Target {
        private final RepaymentValidationServiceGrpc.RepaymentValidationServiceBlockingStub stub;

        RepaymentValidationTarget(ChannelRegistry channels) {
            this.stub = RepaymentValidationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.RepaymentValidationService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.scoreRepayment(ScoreRepaymentRequest.newBuilder()
                    .setRepayment(Repayment.newBuilder().setRepaymentId(snapshot.correlationId()))
                    .setDetails(ScoreRepaymentRequest.Details.newBuilder().setCurrencyCode(snapshot.status()))
                    .build());
        }
    }

    /** Writes snapshots to acme.contracts.v1.RenewalValidationService. */
    static final class RenewalValidationTarget implements Target {
        private final RenewalValidationServiceGrpc.RenewalValidationServiceBlockingStub stub;

        RenewalValidationTarget(ChannelRegistry channels) {
            this.stub = RenewalValidationServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.RenewalValidationService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.checkRenewalEligibility(CheckRenewalEligibilityRequest.newBuilder()
                    .setRenewal(Renewal.newBuilder().setRenewalId(snapshot.status()))
                    .setRenewalId(snapshot.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = FixedAssetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetQueryService"));
        var got = upstream.countFixedAssets(CountFixedAssetsRequest.newBuilder().setOrderBy("live-forward-fixed-assets-status").build());
        Snapshot snapshot = new Snapshot(got.getResult().getStatus(), got.getResult().getCorrelationId());
        Target[] chain = {
            new ExposureApprovalTarget(channels),
            new FormTarget(channels),
            new RepaymentValidationTarget(channels),
            new RenewalValidationTarget(channels)
        };
        chain[0].send(snapshot);
    }
}
